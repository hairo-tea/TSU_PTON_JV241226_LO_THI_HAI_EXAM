package ra.tsu_pton_jv241226.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ra.tsu_pton_jv241226.dto.request.AddRequestDto;
import ra.tsu_pton_jv241226.dto.request.UpdateRequestDto;
import ra.tsu_pton_jv241226.dto.response.APIResponse;
import ra.tsu_pton_jv241226.entity.UrbanPlanning;
import ra.tsu_pton_jv241226.mapper.Mapper;
import ra.tsu_pton_jv241226.repository.UrbanPlanningRepository;
import ra.tsu_pton_jv241226.service.CloundinaryService;
import ra.tsu_pton_jv241226.service.IUrbanPlanningService;

@Service
public class UrbanPlanningServiceImpl implements IUrbanPlanningService {
    @Autowired
    private UrbanPlanningRepository urbanPlanningRepository;
    @Autowired
    private Mapper mapper;
    @Autowired
    private CloundinaryService cloundinaryService;


    @Override
    public APIResponse<Page<UrbanPlanning>, Object> getAllUrbanPlannings(int page, int size, String urbanName) {
        Pageable pageable = PageRequest.of(page, size);
        Page<UrbanPlanning> pagedUrbanPlannings = urbanPlanningRepository.findAndSearchByUrbanName(urbanName, pageable);
        APIResponse<Page<UrbanPlanning>, Object> apiResponse = new APIResponse<>();
        apiResponse.setSuccess(true);
        apiResponse.setMessage("Get All Urban Plannings Successfully");
        apiResponse.setData(pagedUrbanPlannings);
        return apiResponse;
    }

    @Override
    public APIResponse<UrbanPlanning, Object> addUrbanPlanning(AddRequestDto requestDto, MultipartFile file) {
        if (urbanPlanningRepository.existsByUrbanName(requestDto.getUrbanName())) {
            throw new RuntimeException("Urban Name Already Exists");
        }
        String imageUrl = cloundinaryService.upload(file);
        UrbanPlanning newUrbanPlanning = new UrbanPlanning();
        newUrbanPlanning.setUrbanName(requestDto.getUrbanName());
        newUrbanPlanning.setPlanningArea(requestDto.getPlanningArea());
        newUrbanPlanning.setPlanningTime(requestDto.getPlanningTime());
        newUrbanPlanning.setContent(requestDto.getContent());
        newUrbanPlanning.setTimeUnit(requestDto.getTimeUnit());
        newUrbanPlanning.setStartDate(requestDto.getStartDate());
        newUrbanPlanning.setAreaUnit(requestDto.getAreaUnit());
        newUrbanPlanning.setPlanningMap(imageUrl);

        UrbanPlanning saved = urbanPlanningRepository.save(newUrbanPlanning);

        APIResponse<UrbanPlanning, Object> apiResponse = new APIResponse<>();
        apiResponse.setSuccess(true);
        apiResponse.setMessage("Add Urban Planning Successfully");
        apiResponse.setData(saved);
        return apiResponse;

    }

    @Override
    public APIResponse<UrbanPlanning, Object> UpdateUrbanPlanning(UpdateRequestDto requestDto, Integer id, MultipartFile file) throws RuntimeException {
        if (urbanPlanningRepository.existsByUrbanNameAndPlanningIdNot(requestDto.getUrbanName(), id)) {
            throw new RuntimeException("Urban Name Already Exists");
        }
        UrbanPlanning existing = urbanPlanningRepository.findById(id).orElseThrow(() -> new RuntimeException("Urban Planning Not Found"));
        mapper.mapToEntity(requestDto, existing);
        UrbanPlanning updated = urbanPlanningRepository.save(existing);

        APIResponse<UrbanPlanning, Object> apiResponse = new APIResponse<>();
        apiResponse.setSuccess(true);
        apiResponse.setMessage("Update Urban Planning Successfully");
        apiResponse.setData(updated);
        return apiResponse;

    }

    @Override
    public APIResponse<Page<UrbanPlanning>, Object> searchByStatus(Integer status, int page, int size) {
        if (status == null) {
            throw new IllegalArgumentException("Status is not be null");
        }
        if (status < 0 || status > 2) {
            throw new IllegalArgumentException("Status is not between 0 and 2");
        }
        Pageable pageable = PageRequest.of(page, size);
        Page<UrbanPlanning> pagedUrbanPlannings = urbanPlanningRepository.findByStatus(status, pageable);
        APIResponse<Page<UrbanPlanning>, Object> apiResponse = new APIResponse<>();
        apiResponse.setSuccess(true);
        apiResponse.setMessage("Get All Urban Plannings Successfully");
        apiResponse.setData(pagedUrbanPlannings);
        return apiResponse;
    }

}
