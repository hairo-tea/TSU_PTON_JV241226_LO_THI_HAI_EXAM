package ra.tsu_pton_jv241226.mapper;

import org.springframework.stereotype.Component;
import ra.tsu_pton_jv241226.dto.request.AddRequestDto;
import ra.tsu_pton_jv241226.dto.request.UpdateRequestDto;
import ra.tsu_pton_jv241226.entity.UrbanPlanning;

@Component
public class Mapper {
    public UrbanPlanning mapToEntity(AddRequestDto requestDto) {
        UrbanPlanning urbanPlanning = new UrbanPlanning();

        urbanPlanning.setUrbanName(requestDto.getUrbanName());
        urbanPlanning.setPlanningTime(requestDto.getPlanningTime());
        urbanPlanning.setPlanningArea(requestDto.getPlanningArea());
        urbanPlanning.setContent(requestDto.getContent());
        urbanPlanning.setAreaUnit(requestDto.getAreaUnit());
        urbanPlanning.setTimeUnit(requestDto.getTimeUnit());
        return urbanPlanning;

    }

    public UrbanPlanning mapToEntity(UpdateRequestDto requestDto, UrbanPlanning oldPlanning) {

        oldPlanning.setUrbanName(requestDto.getUrbanName());
        oldPlanning.setPlanningTime(requestDto.getPlanningTime());
        oldPlanning.setPlanningArea(requestDto.getPlanningArea());
        oldPlanning.setContent(requestDto.getContent());

        oldPlanning.setAreaUnit(requestDto.getAreaUnit());
        oldPlanning.setTimeUnit(requestDto.getTimeUnit());
        return oldPlanning;

    }
}
