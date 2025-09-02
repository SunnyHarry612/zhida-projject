package com.harry.yudada.controller;

import cn.hutool.core.io.FileUtil;
import com.harry.yudada.common.BaseResponse;
import com.harry.yudada.common.ErrorCode;
import com.harry.yudada.common.ResultUtils;
import com.harry.yudada.constant.FileConstant;
import com.harry.yudada.exception.BusinessException;
import com.harry.yudada.exception.ThrowUtils;
import com.harry.yudada.manager.CosManager;
import com.harry.yudada.mapper.UserAnswerMapper;
import com.harry.yudada.model.dto.file.UploadFileRequest;
import com.harry.yudada.model.dto.statistic.AppAnswerCountDTO;
import com.harry.yudada.model.dto.statistic.AppAnswerResultCountDTO;
import com.harry.yudada.model.entity.User;
import com.harry.yudada.model.enums.FileUploadBizEnum;
import com.harry.yudada.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.util.Arrays;
import java.util.List;

/**
 * APP 统计分析接口
 *
 */
@RestController
@RequestMapping("/app/statistic")
@Slf4j
public class AppStatisticController {

    @Resource
    private UserAnswerMapper userAnswerMapper;

    /**
     * 热门应用回答统计数
     * @return
     */
    @GetMapping("/answer_count")
    public BaseResponse<List<AppAnswerCountDTO>> getAppAnswerCount() {
        return ResultUtils.success(userAnswerMapper.doAppAnswerCount());
    }

    /**
     * 某应用回答结果分布统计（top 10）
     * @param appId
     * @return
     */
    @GetMapping("/answer_result_count")
    public BaseResponse<List<AppAnswerResultCountDTO>> getAppAnswerResultCount(Long appId) {
        ThrowUtils.throwIf(appId == null || appId <=0, ErrorCode.PARAMS_ERROR);
        return ResultUtils.success(userAnswerMapper.doAppAnswerResultCount(appId));
    }
}
