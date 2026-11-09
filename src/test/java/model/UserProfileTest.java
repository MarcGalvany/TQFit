package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class UserProfileTest {
	
	@Test
	void hauriaDeRebutjarEdatInferiorAlMinim() {
	    assertThrows(IllegalArgumentException.class,
	            () -> new UserProfile(15));				//edat meor de 16 anys
	}

}
