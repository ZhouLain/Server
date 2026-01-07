package com.campus.server.service;

import com.campus.server.dto.UserDTO;
import com.campus.server.vo.UserVO;
import java.util.List;

public interface UserService {
    UserVO getUserById(Long id);
    List<UserVO> getAllUsers();
    UserVO createUser(UserDTO userDTO);
}
