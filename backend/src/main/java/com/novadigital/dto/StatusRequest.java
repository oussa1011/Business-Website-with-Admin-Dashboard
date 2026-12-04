package com.novadigital.dto;

import com.novadigital.entity.LeadStatus;
import jakarta.validation.constraints.NotNull;

public record StatusRequest(@NotNull LeadStatus status) {}
