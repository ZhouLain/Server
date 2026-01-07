package com.campus.server.service.impl;

import com.campus.server.dto.UserDTO;
import com.campus.server.entity.User;
import com.campus.server.mapper.UserMapper;
import com.campus.server.service.UserService;
import com.campus.server.vo.UserVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public UserVO getUserById(Long id) {
        User user = userMapper.findById(id);
        if (user == null) {
            return null;
        }
        return convertToVO(user);
    }

    @Override
    public List<UserVO> getAllUsers() {
        return userMapper.findAll().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    public UserVO createUser(UserDTO userDTO) {
        User user = new User();
        BeanUtils.copyProperties(userDTO, user);
        user.setCreateTime(LocalDateTime.now());
        user.setUpdateTime(LocalDateTime.now());
        userMapper.insert(user);
        return convertToVO(user);
    }

    private UserVO convertToVO(User user) {
        UserVO userVO = new UserVO();
        BeanUtils.copyProperties(user, userVO);
        return userVO;
    }
}
