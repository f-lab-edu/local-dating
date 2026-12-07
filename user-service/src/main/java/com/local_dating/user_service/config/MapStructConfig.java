package com.local_dating.user_service.config;

import org.mapstruct.MapperConfig;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

/** 매퍼 구현체를 Spring Bean으로 등록하고 매핑 누락은 컴파일 오류로 처리하는 공통 설정. */
@MapperConfig(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface MapStructConfig {
}
