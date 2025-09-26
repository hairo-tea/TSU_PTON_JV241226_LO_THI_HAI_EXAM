package ra.tsu_pton_jv241226.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.tsu_pton_jv241226.entity.UrbanPlanning;

@Repository
public interface UrbanPlanningRepository extends JpaRepository<UrbanPlanning, Integer> {
    Page<UrbanPlanning> findAndSearchByUrbanName(String urbanName, Pageable pageable);

    boolean existsByUrbanName(String urbanName);

    boolean existsByUrbanNameAndPlanningIdNot(String urbanName, int planningId);

    //tim kiem theo trang thai quy hoach
    Page<UrbanPlanning> findByStatus(Integer planningStatus, Pageable pageable);
}
