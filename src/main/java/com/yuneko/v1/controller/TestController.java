package com.yuneko.v1.controller;

import com.yuneko.v1.generated.api.TestApi;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController implements TestApi {
	@Override
	public ResponseEntity<String> getTest() {
		return ResponseEntity.ok("test");
	}
}