package ra.tsu_pton_jv241226.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.Date;

@Entity
@Table(name = "urban_planning")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class UrbanPlanning {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int planningId;
    @Column(name = "urban_name", nullable = false, length = 100)
    private String urbanName;
    @Column(name = "planning_area", nullable = false)
    private double planningArea;
    @Column(name = "area_unit", nullable = false, length = 10)
    private String areaUnit;
    @Column(name = "start_date")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;
    @Column(name = "planning_time", nullable = false, length = 10)
    private int planningTime;
    @Column(name = "time_unit", nullable = false,length = 10)
    private String timeUnit;
    @Column(name = "planning_map", nullable = false)
    private String planningMap;
    @Column(name = "content", nullable = false)
    private String content;
    @Column(name = "status")
    private int status = 1;
}
