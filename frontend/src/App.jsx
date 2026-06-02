import { useEffect, useMemo, useState } from 'react';
import { getJson, postJson } from './api';

const initialSubmission = {
  learnerId: 'stu-1001',
  subjectCode: 'MATHS',
  score: 42,
  feedback: 'Needs more support on fractions.',
};

function StatCard({ label, value, hint }) {
  return (
    <article className="stat-card">
      <span className="stat-label">{label}</span>
      <strong className="stat-value">{value}</strong>
      <span className="stat-hint">{hint}</span>
    </article>
  );
}

function Section({ title, children, eyebrow }) {
  return (
    <section className="panel">
      <div className="panel-heading">
        <span>{eyebrow}</span>
        <h2>{title}</h2>
      </div>
      {children}
    </section>
  );
}

function ListBlock({ items, renderItem, emptyLabel }) {
  if (!items?.length) {
    return <p className="empty-state">{emptyLabel}</p>;
  }

  return (
    <div className="stack">
      {items.map((item, index) => (
        <div key={item.id ?? index} className="list-item">
          {renderItem(item)}
        </div>
      ))}
    </div>
  );
}

export default function App() {
  const [users, setUsers] = useState([]);
  const [selectedLearner, setSelectedLearner] = useState('stu-1001');
  const [dashboard, setDashboard] = useState(null);
  const [curriculum, setCurriculum] = useState({ subjects: [], resources: [], offlinePackages: [] });
  const [analytics, setAnalytics] = useState(null);
  const [adminOverview, setAdminOverview] = useState(null);
  const [studentAssessments, setStudentAssessments] = useState([]);
  const [studentSubmissions, setStudentSubmissions] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [submission, setSubmission] = useState(initialSubmission);
  const studentUsers = useMemo(() => users.filter((user) => user.role === 'STUDENT'), [users]);

  async function loadAll(learnerId) {
    setLoading(true);
    setError('');
    try {
      const [usersResult, dashboardResult, subjectsResult, resourcesResult, packagesResult, analyticsResult, adminResult, assessmentsResult, submissionsResult] =
        await Promise.all([
          getJson('/users'),
          getJson(`/students/${learnerId}/dashboard`),
          getJson('/curriculum/subjects?grade=10'),
          getJson('/curriculum/resources'),
          getJson('/curriculum/offline-packages'),
          getJson('/analytics/overview'),
          getJson('/admin/overview'),
          getJson(`/students/${learnerId}/assessments`),
          getJson(`/students/${learnerId}/submissions`),
        ]);

      setUsers(usersResult.items ?? []);
      setDashboard(dashboardResult);
      setCurriculum({
        subjects: subjectsResult.items ?? [],
        resources: resourcesResult.items ?? [],
        offlinePackages: packagesResult.items ?? [],
      });
      setAnalytics(analyticsResult);
      setAdminOverview(adminResult);
      setStudentAssessments(assessmentsResult.items ?? []);
      setStudentSubmissions(submissionsResult.items ?? []);
      if (!studentUsers.length && usersResult.items?.length) {
        setSelectedLearner(usersResult.items.find((user) => user.role === 'STUDENT')?.id ?? learnerId);
      }
    } catch (requestError) {
      setError(requestError.message);
    } finally {
      setLoading(false);
    }
  }

  useEffect(() => {
    setSubmission((current) => ({ ...current, learnerId: selectedLearner }));
    loadAll(selectedLearner);
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [selectedLearner]);

  async function handleSubmit(event) {
    event.preventDefault();
    await postJson(`/assessments/as-maths-1/submissions`, submission);
    await loadAll(selectedLearner);
  }

  const stats = [
    { label: 'Completion', value: `${dashboard?.completionPercent?.toFixed?.(0) ?? 0}%`, hint: 'Learning paths completed' },
    { label: 'Average score', value: `${dashboard?.averageScore?.toFixed?.(0) ?? 0}%`, hint: 'Current learner average' },
    { label: 'At risk', value: dashboard?.atRisk ? 'Yes' : 'No', hint: 'Early intervention flag' },
    { label: 'Subjects', value: `${curriculum.subjects.length}`, hint: 'CAPS subjects available' },
  ];

  return (
    <div className="app-shell">
      <aside className="sidebar">
        <div className="brand">
          <span className="brand-mark">GS</span>
          <div>
            <p className="brand-kicker">Government School LMS</p>
            <h1>Student-first CAPS learning</h1>
          </div>
        </div>

        <div className="sidebar-card">
          <p className="sidebar-title">Learner</p>
          <label className="field-label" htmlFor="learner">
            Active student
          </label>
          <select
            id="learner"
            className="select"
            value={selectedLearner}
            onChange={(event) => setSelectedLearner(event.target.value)}
          >
            {studentUsers.length ? (
              studentUsers.map((user) => (
                <option key={user.id} value={user.id}>
                  {user.displayName}
                </option>
              ))
            ) : (
              <option value="stu-1001">Amina Mthembu</option>
            )}
          </select>
          <p className="sidebar-note">
            Offline packs, intervention alerts, and assessment feedback all follow the selected learner.
          </p>
        </div>

        <div className="sidebar-card">
          <p className="sidebar-title">System status</p>
          <ul className="status-list">
            <li>MongoDB-backed API</li>
            <li>React client via Vite</li>
            <li>CAPS-aligned resources</li>
            <li>Low-data friendly payloads</li>
          </ul>
        </div>
      </aside>

      <main className="content">
        <header className="hero">
          <div>
            <p className="eyebrow">LMS dashboard</p>
            <h2>{dashboard?.displayName ?? 'Learner'} overview</h2>
            <p className="hero-copy">
              Curriculum access, formative assessment, analytics, and support signals in one place.
            </p>
          </div>
          <div className="hero-meta">
            <span>{analytics?.learners ?? 0} learners tracked</span>
            <span>{adminOverview?.remediationPlans ?? 0} active support plans</span>
            <span>{curriculum.resources.length} resource links</span>
          </div>
        </header>

        {error ? <div className="error-banner">{error}</div> : null}
        {loading ? <div className="loading-banner">Loading learner workspace...</div> : null}

        <section className="stats-grid">
          {stats.map((stat) => (
            <StatCard key={stat.label} {...stat} />
          ))}
        </section>

        <section className="grid-two">
          <Section title="CAPS subjects" eyebrow="Curriculum">
            <ListBlock
              items={curriculum.subjects}
              emptyLabel="No subjects loaded."
              renderItem={(item) => (
                <div className="row">
                  <div>
                    <strong>{item.name}</strong>
                    <p>{item.description}</p>
                  </div>
                  <span className="badge">Grade {item.grade}</span>
                </div>
              )}
            />
          </Section>

          <Section title="Annual teaching plans" eyebrow="CAPS planning">
            <ListBlock
              items={dashboard?.annualTeachingPlans ?? []}
              emptyLabel="No teaching plans loaded."
              renderItem={(item) => (
                <div className="row">
                  <div>
                    <strong>{item.subjectCode}</strong>
                    <p>{item.summary}</p>
                  </div>
                  <span className="badge">Term {item.term}</span>
                </div>
              )}
            />
          </Section>
        </section>

        <section className="grid-two">
          <Section title="Official CAPS resources" eyebrow="Learning support">
            <ListBlock
              items={dashboard?.officialResources ?? []}
              emptyLabel="No official resources available."
              renderItem={(item) => (
                <div className="row">
                  <div>
                    <strong>{item.title}</strong>
                    <p>{item.source}</p>
                  </div>
                  <a className="link" href={item.url} target="_blank" rel="noreferrer">
                    Open
                  </a>
                </div>
              )}
            />
          </Section>

          <Section title="Offline packs" eyebrow="Low-data mode">
            <ListBlock
              items={curriculum.offlinePackages}
              emptyLabel="No offline packages loaded."
              renderItem={(item) => (
                <div className="row">
                  <div>
                    <strong>{item.title}</strong>
                    <p>Grade {item.grade}</p>
                  </div>
                  <span className="badge">{Math.round((item.sizeBytes ?? 0) / 1000)} KB</span>
                </div>
              )}
            />
          </Section>
        </section>

        <section className="grid-two">
          <Section title="Learning and support" eyebrow="Progress">
            <ListBlock
              items={dashboard?.learningPaths ?? []}
              emptyLabel="No learning paths available."
              renderItem={(item) => (
                <div className="row">
                  <div>
                    <strong>{item.subjectCode}</strong>
                    <p>{item.remainingUnits?.length ?? 0} units remaining • {item.progressPercent}% complete</p>
                  </div>
                  <span className="badge">{item.masteryBased ? 'Mastery' : 'Linear'}</span>
                </div>
              )}
            />
            <div className="split-info">
              <div>
                <span className="split-label">Risk signals</span>
                <p>{dashboard?.riskSignals?.length ?? 0} active learner signals</p>
              </div>
              <div>
                <span className="split-label">Alerts</span>
                <p>{dashboard?.alerts?.length ?? 0} unread alerts</p>
              </div>
            </div>
          </Section>

          <Section title="Quick assessment submission" eyebrow="Practice">
            <form className="form" onSubmit={handleSubmit}>
              <label>
                Learner ID
                <input
                  className="input"
                  value={submission.learnerId}
                  onChange={(event) => setSubmission((current) => ({ ...current, learnerId: event.target.value }))}
                />
              </label>
              <label>
                Subject code
                <input
                  className="input"
                  value={submission.subjectCode}
                  onChange={(event) => setSubmission((current) => ({ ...current, subjectCode: event.target.value }))}
                />
              </label>
              <label>
                Score
                <input
                  className="input"
                  type="number"
                  min="0"
                  max="100"
                  value={submission.score}
                  onChange={(event) => setSubmission((current) => ({ ...current, score: Number(event.target.value) }))}
                />
              </label>
              <label>
                Feedback
                <textarea
                  className="input textarea"
                  value={submission.feedback}
                  onChange={(event) => setSubmission((current) => ({ ...current, feedback: event.target.value }))}
                />
              </label>
              <button className="button" type="submit">Submit result</button>
            </form>
          </Section>
        </section>

        <section className="grid-two">
          <Section title="Assessments" eyebrow="Feedback">
            <ListBlock
              items={dashboard?.upcomingAssessments ?? []}
              emptyLabel="No upcoming assessments."
              renderItem={(item) => (
                <div className="row">
                  <div>
                    <strong>{item.title}</strong>
                    <p>{item.assessmentType} • due {item.dueDate}</p>
                  </div>
                  <span className="badge">{item.subjectCode}</span>
                </div>
              )}
            />
            <h3 className="section-subtitle">Recent submissions</h3>
            <ListBlock
              items={studentSubmissions}
              emptyLabel="No submissions recorded yet."
              renderItem={(item) => (
                <div className="row">
                  <div>
                    <strong>{item.assessmentId}</strong>
                    <p>Score: {item.score} • {item.feedback}</p>
                  </div>
                  <span className="badge">{new Date(item.submittedAt).toLocaleDateString()}</span>
                </div>
              )}
            />
          </Section>

          <Section title="Admin and analytics" eyebrow="Leadership">
            <div className="split-info">
              <div>
                <span className="split-label">School overview</span>
                <p>{adminOverview?.totalLearners ?? 0} learners, {adminOverview?.totalTeachers ?? 0} teachers</p>
              </div>
              <div>
                <span className="split-label">Risk overview</span>
                <p>{analytics?.atRiskLearners ?? 0} at-risk learners</p>
              </div>
            </div>
            <ListBlock
              items={dashboard?.alerts ?? []}
              emptyLabel="No alerts loaded."
              renderItem={(item) => (
                <div className="row">
                  <div>
                    <strong>{item.title}</strong>
                    <p>{item.message}</p>
                  </div>
                  <span className="badge">{item.channel}</span>
                </div>
              )}
            />
          </Section>
        </section>
      </main>
    </div>
  );
}

