package com.syeed.eservices.registration;

import java.time.Instant;

public record CustomerResponse(Long customerId, String fullName, Instant createdAt) {}