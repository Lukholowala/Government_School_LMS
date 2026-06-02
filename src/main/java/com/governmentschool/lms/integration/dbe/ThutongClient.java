package com.governmentschool.lms.integration.dbe;

import com.governmentschool.lms.curriculum.CurriculumResource;
import java.util.List;

public interface ThutongClient {

    List<CurriculumResource> search(String query);
}

