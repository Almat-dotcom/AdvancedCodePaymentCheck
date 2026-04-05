package kz.shortkat.advancedcodeloyaltysystem.service.userlimit;

import kz.shortkat.advancedcodeloyaltysystem.UserLimits;

public interface UserLimitsRepository {
    UserLimits findByUserId(String userId);
}
