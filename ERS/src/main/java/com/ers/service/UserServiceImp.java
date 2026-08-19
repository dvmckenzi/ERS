package com.ers.service;

import com.ers.controllers.UserController;
import com.ers.dao.UserDAOImp;
import com.ers.model.User;
import com.ers.utils.PasswordUtil;
import com.ers.utils.UserCreateException;
import com.ers.utils.UserLoginException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.sql.SQLException;
import java.util.Arrays;

public class UserServiceImp {

    public static UserDAOImp userDAO = new UserDAOImp();
    private static final Logger logger = LoggerFactory.getLogger(UserServiceImp.class);

    //Checks for valid data entry. Throws custom exception on invalid data according to constraints

    public void createUser(User user) throws Exception {

        //Error constraint checks
        if (user == null) {

            throw new UserCreateException("Null user");

        } else if (user.getFirstName().trim().isEmpty() || user.getLastName().trim().isEmpty()) {

            throw new UserCreateException("First name or last name is empty");
        } else if (user.getUsername().trim().isEmpty()) {

            throw new UserCreateException("Username is empty");
        } else if (user.getPassword().trim().isBlank()) {

            throw new UserCreateException("Password is empty");
        } else if (user.getDepartment().trim().isEmpty()) {

            throw new UserCreateException("Department is empty");
        } else {
//            StringBuilder sb = new StringBuilder();
//            String passHash;
//            byte[] passSalt = PasswordUtil.generateSalt();
//            passHash = PasswordUtil.hashPassword(user.getPassword(), passSalt);
//            sb.append(passHash);
//
//            for (int i = 0; i < passSalt.length; i++) {
//                sb.append(':');
//                sb.append(passSalt[i]);
//            }
//
//            user.setPassword(sb.toString());
            userDAO.createUser(user);
        }

    }

    public void login(String username, String password,User user) throws Exception {
            //Access database to find username and obtain password along with salt
            String pwdHolder = userDAO.getHashedPwd(username,user);

            if(pwdHolder == null){
                throw new UserLoginException("username not found");
            }
             if(!pwdHolder.equals(password)){
                throw new UserLoginException("password not a match");
             }

            //The password is stored in the database as a string with the format "hashedPassword:salt1:salt2:...:saltN"
            //This takes the string and split the hash in the first array spot and the salt in the rest of the array.
            // The salt is then converted to a byte array for verification.
//            String[] pwdAndSalt = pwdHolder.split(":");
//            String hashedPwd = pwdAndSalt[0].trim();
//
//            byte [] salt = new byte[pwdAndSalt.length - 1];
//
//            for (int i = 1; i < pwdAndSalt.length; i++) {
//                salt[i-1] = Byte.valueOf(pwdAndSalt[i]);
//            }
//
//            if (!PasswordUtil.verifyPassword(password, hashedPwd, salt))
//            {
//                throw new UserLoginException("invalid password");
//            }
        }
}
