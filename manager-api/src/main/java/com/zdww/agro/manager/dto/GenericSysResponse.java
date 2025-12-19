package com.zdww.agro.manager.dto;

import com.zdww.agro.api.BaseResponse;
import lombok.*;

/**
 * @ClassName GenericCatalogResponse
 * @Description: TODO
 * @Author xuzil
 * @Date 2021/2/8
 * @Version V1.0
 **/
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class GenericSysResponse extends BaseResponse {
    private SysDto sysDtao;
}
