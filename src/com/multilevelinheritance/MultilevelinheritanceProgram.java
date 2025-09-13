package com.multilevelinheritance;

public class MultilevelinheritanceProgram {
	static class Dadaji{
		void scooter()
		{
			System.out.println("Babaj");
		}
	}
		static class Papa extends Dadaji{
			void car()
			{
				System.out.println("TVTV");
			}
				
			}
		
		static class Son extends Papa{
			void cycle() {
				System.out.println("Altuauas");
				
			}
		
		}
	
	

	public static void main(String[] args) {
		Son s1=new Son();
		s1.car();
		s1.scooter();
		s1.cycle();
		
		
		
		}
	}

    
	


