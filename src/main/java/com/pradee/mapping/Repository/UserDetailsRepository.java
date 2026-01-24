package com.pradee.mapping.Repository;

import com.pradee.mapping.bean.UserDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserDetailsRepository extends JpaRepository<UserDetails, Long> {
}
