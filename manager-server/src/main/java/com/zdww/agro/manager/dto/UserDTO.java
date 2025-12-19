package com.zdww.agro.manager.dto;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class UserDTO {

    private String userName;

    private String password;

    private String mobile;

    private String keyUuid;

    private String appCodeKeyUuid;

    private String publicKey;

    private String appCodePublicKey;

    private String imageId;

    private String appCode;
}
