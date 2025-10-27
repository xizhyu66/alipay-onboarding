package org.example.model.dto;

import lombok.Data;

/**
 * 图片上传请求
 */
@Data
public class ImageUploadRequest {

    /**
     * 图片类型：
     * BUSINESS_LICENSE - 营业执照
     * ID_CARD_FRONT - 身份证正面
     * ID_CARD_BACK - 身份证反面
     * SHOP_SIGN_BOARD - 门头照
     * SHOP_INTERIOR - 内景照
     */
    private String imageType;

    /**
     * 图片文件路径
     */
    private String imageFilePath;

    /**
     * 图片名称
     */
    private String imageName;

    public ImageUploadRequest(String imageType, String imageFilePath) {
        this.imageType = imageType;
        this.imageFilePath = imageFilePath;
    }
}
