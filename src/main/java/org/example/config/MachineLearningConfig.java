package org.example.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.beans.factory.annotation.Value;

/**
 * 机器学习配置类
 * 管理机器学习模型的参数和配置项
 */
@Configuration
@PropertySource(value = "classpath:ml.properties", ignoreResourceNotFound = true)
public class MachineLearningConfig {
    
    // 机器学习预测阈值
    @Value("${ml.prediction.threshold:0.7}")
    private double predictionThreshold;
    
    // 模型类型：local（本地模型）、rest（REST API）、large（大模型）
    @Value("${ml.model.type:local}")
    private String modelType;
    
    // REST API模型地址
    @Value("${ml.model.rest.url:http://localhost:5000/api/predict}")
    private String restApiUrl;
    
    // 大模型API密钥
    @Value("${ml.model.large.api.key:}")
    private String largeModelApiKey;
    
    // 大模型API地址
    @Value("${ml.model.large.api.url:}")
    private String largeModelApiUrl;
    
    // 是否启用机器学习
    @Value("${ml.enabled:false}")
    private boolean enabled;
    
    // 是否启用模型自动更新
    @Value("${ml.model.auto.update:false}")
    private boolean autoUpdate;
    
    // 模型文件路径
    @Value("${ml.model.file.path:models/adr_classifier.model}")
    private String modelFilePath;
    
    // 特征缩放开关
    @Value("${ml.feature.scaling:true}")
    private boolean featureScaling;
    
    // 数据采样比例
    @Value("${ml.data.sample.ratio:1.0}")
    private double dataSampleRatio;
    
    // 构造函数
    public MachineLearningConfig() {
    }
    
    // Getter和Setter方法
    public double getPredictionThreshold() {
        return predictionThreshold;
    }
    
    public void setPredictionThreshold(double predictionThreshold) {
        this.predictionThreshold = predictionThreshold;
    }
    
    public String getModelType() {
        return modelType;
    }
    
    public void setModelType(String modelType) {
        this.modelType = modelType;
    }
    
    public String getRestApiUrl() {
        return restApiUrl;
    }
    
    public void setRestApiUrl(String restApiUrl) {
        this.restApiUrl = restApiUrl;
    }
    
    public String getLargeModelApiKey() {
        return largeModelApiKey;
    }
    
    public void setLargeModelApiKey(String largeModelApiKey) {
        this.largeModelApiKey = largeModelApiKey;
    }
    
    public String getLargeModelApiUrl() {
        return largeModelApiUrl;
    }
    
    public void setLargeModelApiUrl(String largeModelApiUrl) {
        this.largeModelApiUrl = largeModelApiUrl;
    }
    
    public boolean isEnabled() {
        return enabled;
    }
    
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
    
    public boolean isAutoUpdate() {
        return autoUpdate;
    }
    
    public void setAutoUpdate(boolean autoUpdate) {
        this.autoUpdate = autoUpdate;
    }
    
    public String getModelFilePath() {
        return modelFilePath;
    }
    
    public void setModelFilePath(String modelFilePath) {
        this.modelFilePath = modelFilePath;
    }
    
    public boolean isFeatureScaling() {
        return featureScaling;
    }
    
    public void setFeatureScaling(boolean featureScaling) {
        this.featureScaling = featureScaling;
    }
    
    public double getDataSampleRatio() {
        return dataSampleRatio;
    }
    
    public void setDataSampleRatio(double dataSampleRatio) {
        this.dataSampleRatio = dataSampleRatio;
    }
    
    @Override
    public String toString() {
        return "MachineLearningConfig{\n" +
                "predictionThreshold=" + predictionThreshold +
                ", modelType='" + modelType + "'" +
                ", restApiUrl='" + restApiUrl + "'" +
                ", enabled=" + enabled +
                ", modelFilePath='" + modelFilePath + "'" +
                '}';
    }
}