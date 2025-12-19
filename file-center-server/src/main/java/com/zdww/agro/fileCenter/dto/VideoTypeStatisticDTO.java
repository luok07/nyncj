package com.zdww.agro.fileCenter.dto;

import lombok.*;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Accessors(chain = true)
public class VideoTypeStatisticDTO {

    private List<String> videoType;

    private List<Integer> fileNum;
}
