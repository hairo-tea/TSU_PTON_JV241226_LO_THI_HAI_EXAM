package ra.tsu_pton_jv241226.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ra.tsu_pton_jv241226.dto.request.AddRequestDto;
import ra.tsu_pton_jv241226.dto.request.UpdateRequestDto;
import ra.tsu_pton_jv241226.dto.response.APIResponse;
import ra.tsu_pton_jv241226.entity.UrbanPlanning;
import ra.tsu_pton_jv241226.service.IUrbanPlanningService;


@RestController
@RequestMapping("/api/v1/plannings")
public class UrbanPlanningController {
    @Autowired
    private IUrbanPlanningService urbanPlanningService;

    @GetMapping
    public ResponseEntity<APIResponse<Page<UrbanPlanning>, Object>> getUrbanPlannings(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "5") int size,
            @RequestParam(name = "search", required = false) String search
    ) {
        return new ResponseEntity<>(urbanPlanningService.getAllUrbanPlannings(page, size, search), HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<APIResponse<UrbanPlanning, Object>> addUrbanPlannings(
            @Valid
            @ModelAttribute AddRequestDto requestDto,
            @RequestPart("file") MultipartFile file
    ) {
        return new ResponseEntity<>(urbanPlanningService.addUrbanPlanning(requestDto,file), HttpStatus.CREATED);
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<APIResponse<UrbanPlanning, Object>> updateUrbanPlannings(
            @Valid
            @ModelAttribute UpdateRequestDto requestDto,
            @PathVariable Integer id,
            @RequestPart("file") MultipartFile file
    ) throws RuntimeException {
        return new ResponseEntity<>(urbanPlanningService.UpdateUrbanPlanning(requestDto, id, file), HttpStatus.CREATED);
    }

    @GetMapping("/search/by-status")
    public ResponseEntity<APIResponse<Page<UrbanPlanning>, Object>> getUrbanPlanningsByStatus(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "5") int size,
            @RequestParam(name = "status", required = false) Integer status
    ) {
        return new ResponseEntity<>(urbanPlanningService.searchByStatus(page, size, status), HttpStatus.OK);
    }
}
