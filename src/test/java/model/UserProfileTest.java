package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class UserProfileTest {
	
	
	//Edat correcte
	@Test
	void hauriaDeRebutjarEdatInferiorAlMinim() {
	    assertThrows(IllegalArgumentException.class,
	            () -> new UserProfile(15));				//edat menor de 16 anys
	}
	
	@Test
	void hauriaDeRebutjarEdatSuperiorAlMaxim() {
	    assertThrows(IllegalArgumentException.class, 
	            () -> new UserProfile(81));				//edat major de 80 anys
	}

}
