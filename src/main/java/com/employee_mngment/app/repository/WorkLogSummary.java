package com.employee_mngment.app.repository;

import java.math.BigDecimal;
import java.time.LocalDate;

public interface WorkLogSummary {
    String getFirstName();
    String getLastName();
    LocalDate getWorkDate();
    BigDecimal getHoursWorked();
}
