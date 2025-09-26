package ra.tsu_pton_jv241226.service;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ra.tsu_pton_jv241226.dto.request.AddRequestDto;
import ra.tsu_pton_jv241226.dto.request.UpdateRequestDto;
import ra.tsu_pton_jv241226.dto.response.APIResponse;
import ra.tsu_pton_jv241226.entity.UrbanPlanning;

@Service
public interface IUrbanPlanningService {
    APIResponse<Page<UrbanPlanning>, Object> getAllUrbanPlannings(int page, int size, String urbanName);
    APIResponse<UrbanPlanning, Object> addUrbanPlanning(AddRequestDto requestDto, MultipartFile file);
    APIResponse<UrbanPlanning, Object> UpdateUrbanPlanning(UpdateRequestDto requestDto, Integer id, MultipartFile file);
    APIResponse<Page<UrbanPlanning>, Object> searchByStatus(Integer status, int page, int size);

}
