package Student_Managements;


import java.util.*;

public class StudentManager {
	
	private List<Students>  s2 = new ArrayList<>();
	
	public void  addStudents(Students s) {
		s2.add(s);
		System.out.println("Successfully added student Details...");
	}
	
	public void displayall() {
		if(s2.isEmpty()) {
			System.out.println("There is no data is exist...");
			
		}
		else {
			for(Students s:s2) {
				System.out.println(s);
			}
		}
	}
	
	public Students getDeatilsById(int id) {
		for(Students s:s2) {
			if(s.getId() == id) {
				return s;
			}
		}
		return null;
		
	}
	public Students  searchByName(String name) {
		for(Students s:s2) {
			if(s.getName().toLowerCase().contains(name.toLowerCase())) {
				return s;
			}
		}
		return null;
	}
	
	
	
	public String DeleteStudentData(int id) {
		Students s = getDeatilsById(id);
		if(s!=null) {
			s2.remove(s);
			return "successfully deleted the data";
		}
		return "no data of student has exixt";
	}
	
	
	public List<Students> sortByName() {
		s2.sort(Comparator.comparing(Students::getName));
		System.out.println("Successfully Sorted");
		return s2;
	}
	
	
	public List<Students> sortByMark() {
		s2.sort(Comparator.comparing(Students::getMarks).reversed());
		System.out.println("Successfully Sorted marks");
		return s2;
	}
	
	public void topThree(){
		sortByMark();
		for(int i=0;i<Math.min(3,s2.size());i++) {
			System.out.println(s2.get(i));
		}
	}
	public void calculateAverage() {
		
		if(s2.isEmpty()) {
			System.out.println("There is no one is average to find because there is no data");
		}
		int count = 0;
		for(Students s:s2) {
			count+=s.getMarks();
			
		}
		System.out.println("the Average marks is:"+count / s2.size());
	}
	public void Updatename(String name, int id) {
		Students s = getDeatilsById(id);
		s.setName(name);
		System.out.println("Successfully updated the name ");
		
	}
	
	

}
