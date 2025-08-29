package com.newgen.controller;

import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.newgen.model.UserAllDetails;
import com.newgen.services.AccountCreationLogic;

@RestController
@CrossOrigin(origins = "http://localhost:3000") // allow React frontend
public class SaveDataAPI {

	private final String UploadDIR = "src/main/resources/UploadedImages/";

	@Autowired
	private AccountCreationLogic accountCreationLogic;

	@PostMapping("/createNewAccount")
	public UserAllDetails createAccount(@RequestBody UserAllDetails allDetails) {
		return accountCreationLogic.getUserData(allDetails);
	}

	@PostMapping("/uploadDocument")
	public String uploadDocument(@RequestParam("file") MultipartFile file) {
		try {
			File uploadeDir = new File(UploadDIR);
			if (!uploadeDir.exists()) {
				if (uploadeDir.mkdir()) {
					System.out.println("Error in creating dir:" + UploadDIR);
				}
			} else {
				String fileName = file.getOriginalFilename();
				String filePath = UploadDIR + fileName;

				file.transferTo(new File(filePath));

				return "File uploaded successfully: " + fileName;
			}
		} catch (Exception e) {
			System.out.println("Error while uploading image");
			return "Error while uploading image";
		}

		return "";

	}

}
