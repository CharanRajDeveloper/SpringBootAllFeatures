package com.test.scopeCheck;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

@Service
@Scope("singleton")
public class Products {
	public Products() {
		System.out.println("ProtoType");
	}
}
