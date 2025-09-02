package com.harry.yudada.model.vo;

import cn.hutool.json.JSONUtil;
import com.harry.yudada.model.entity.UserAnswer;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/**
 * 用户答案视图
 *
 */
@Data
public class UserAnswerVO implements Serializable {
    /**
     *
     */
    private Long id;

    /**
     * 应用 id
     */
    private Long appId;

    /**
     * 应用类型（0-得分类，1-角色测评类）
     */
    private Integer appType;

    /**
     * 评分策略（0-自定义，1-AI）
     */
    private Integer scoringStrategy;

    /**
     * 用户答案（JSON 数组）
     */
    private List<String> choices;

    /**
     * 评分结果 id
     */
    private Long resultId;

    /**
     * 结果名称，如物流师
     */
    private String resultName;

    /**
     * 结果描述
     */
    private String resultDesc;

    /**
     * 结果图标
     */
    private String resultPicture;

    /**
     * 得分
     */
    private Integer resultScore;

    /**
     * 用户 id
     */
    private Long userId;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 创建用户信息
     */
    private UserVO user;

    /**
     * 封装类转对象
     *
     * @param userAnswerVO
     * @return
     */
    public static UserAnswer voToObj(UserAnswerVO userAnswerVO) {
        if (userAnswerVO == null) {
            return null;
        }
        UserAnswer userAnswer = new UserAnswer();
        BeanUtils.copyProperties(userAnswerVO, userAnswer);
        userAnswer.setChoices(JSONUtil.toJsonStr(userAnswerVO.getChoices()));
        return userAnswer;
    }

    /**
     * 对象转封装类
     *
     * @param userAnswer
     * @return
     */
    public static UserAnswerVO objToVo(UserAnswer userAnswer) {
        if (userAnswer == null) {
            return null;
        }
        UserAnswerVO userAnswerVO = new UserAnswerVO();
        BeanUtils.copyProperties(userAnswer, userAnswerVO);
        // 处理choices字段
        String choicesStr = userAnswer.getChoices();
        if (choicesStr == null || choicesStr.trim().isEmpty()) {
            userAnswerVO.setChoices(Collections.emptyList());
        } else {
            try {
                // 确保字符串是有效的JSON数组格式
                String trimmed = choicesStr.trim();
                if (!trimmed.startsWith("[") || !trimmed.endsWith("]")) {
                    // 如果不是有效数组格式，尝试修复或转换为数组
                    if (trimmed.startsWith("{") && trimmed.endsWith("}")) {
                        // 如果是JSON对象格式，包装成数组
                        choicesStr = "[" + trimmed + "]";
                    } else {
                        // 如果是普通字符串，创建单元素数组
                        choicesStr = "[\"" + trimmed.replace("\"", "\\\"") + "\"]";
                    }
                }
                userAnswerVO.setChoices(JSONUtil.toList(choicesStr, String.class));
            } catch (Exception e) {
                // 解析失败时记录错误并返回空列表
                System.err.println("Failed to parse choices: " + choicesStr);
                userAnswerVO.setChoices(Collections.emptyList());
            }
        }
        return userAnswerVO;
    }
}