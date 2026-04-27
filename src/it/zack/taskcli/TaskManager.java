package it.zack.taskcli;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.*;
import java.time.LocalDate;
import java.time.LocalTime;	


public class TaskManager {
	private static ArrayList<Task> listTasks = new ArrayList<Task>();
	
	public TaskManager(){};
	
	public static String add (String Description) {
		
		Task newTask = new Task(Integer.toString(listTasks.size() + 1), Description, LocalTime.now().toString());
		listTasks.add(newTask);
		return newTask.getId();
		
	}
	
	public static void delete (String taskId) {
		for (int i = 0; i < listTasks.size(); i++) {
			
			Task t = listTasks.get(i);

			if ((t.getId()).equals(taskId)) {
				listTasks.remove(i);
			}
		}
	}

	public static void update (String taskId, String newDescription) {
		for (int i = 0; i < listTasks.size(); i++) {
			
			Task t = listTasks.get(i);

			if ((t.getId()).equals(taskId)) {
				
				t.setDescription(newDescription);
				t.setUpdatedAt(LocalTime.now().toString());
				listTasks.set(i, t);
				
			}
		}
	}
	
	public static void markInPorgress(String taskId) {
		for (int i = 0; i < listTasks.size(); i++) {
			
			Task t = listTasks.get(i);

			if ((t.getId()).equals(taskId)) {
				
				t.setStatus("in-progress");
				t.setUpdatedAt(LocalTime.now().toString());
				listTasks.set(i, t);
				
			}
		}
	}
	
	public static void markDone(String taskId) {
		for (int i = 0; i < listTasks.size(); i++) {
			
			Task t = listTasks.get(i);

			if ((t.getId()).equals(taskId)) {
				
				t.setStatus("done");
				t.setUpdatedAt(LocalTime.now().toString());
				listTasks.set(i, t);
				
			}
		}
	}
	
	public static void listTasks() {
		for(Task t : listTasks) {
			System.out.println
			("""
			Id:%s -- Date: %s -- LastUpdate: %s
			"%s"
			Status: %s.		
			""".formatted(
					t.getId(),
					t.getCreatedAt(),
					t.getUpdatedAt(),
					t.getDescription(),
					t.getStatus())
					);
		}
	}
	
	public static void listTasksDone() {
		for(Task t : listTasks) {
			if( (t.getStatus()).equals("done")) {
				System.out.println
				("""
				Id:%s -- Date: %s -- LastUpdate: %s
				"%s"
				Status: %s.		
				""".formatted(
						t.getId(),
						t.getCreatedAt(),
						t.getUpdatedAt(),
						t.getDescription(),
						t.getStatus())
						);
			}
			
		}
	}
	
	public static void listTasksTodo() {
		for(Task t : listTasks) {
			if( (t.getStatus()).equals("todo")) {
				System.out.println
				("""
				Id:%s -- Date: %s -- LastUpdate: %s
				"%s"
				Status: %s.		
				""".formatted(
						t.getId(),
						t.getCreatedAt(),
						t.getUpdatedAt(),
						t.getDescription(),
						t.getStatus())
						);
			}
			
		}
	}
	
	public static void listTasksInProgress() {
		for(Task t : listTasks) {
			if( (t.getStatus()).equals("in-progress")) {
				System.out.println
				("""
				Id:%s -- Date: %s -- LastUpdate: %s
				"%s"
				Status: %s.		
				""".formatted(
						t.getId(),
						t.getCreatedAt(),
						t.getUpdatedAt(),
						t.getDescription(),
						t.getStatus())
						);
			}
			
		}
	}
	
	
	public static void load(Path path) {
		
		try {
			List<String> content = Files.readAllLines(path);
			
			for (String line : content) {
				
				if(!line.equals("[") && !line.equals("]")) {
					

					char stopChar = '"';
					
					//{"id":"1","descritpion":"uni project","status":"todo","createdAt":"5768595","updatedAt":"null"}
					
					int indexId = line.indexOf("id");
					indexId += 5;
					
					int indexDescription = line.indexOf("description");
					indexDescription += 14;
					
					int indexStatus = line.indexOf("status");
					indexStatus += 9;
					
					int indexCreatedAt = line.indexOf("createdAt");
					indexCreatedAt += 12;
					
					int indexUpdatedAt = line.indexOf("updatedAt");
					indexUpdatedAt += 12;
					
					String id = line.substring(indexId, line.indexOf(stopChar, indexId));
					String description = line.substring(indexDescription,line.indexOf(stopChar, indexDescription));
					String status = line.substring(indexStatus, line.indexOf(stopChar, indexStatus));
					String createdAt = line.substring(indexCreatedAt,line.indexOf(stopChar, indexCreatedAt));
					String updatedAt = line.substring(indexUpdatedAt, line.indexOf(stopChar, indexUpdatedAt));
					
					Task task = new Task(id, description, status, createdAt, updatedAt);
					
					listTasks.add(task);
					
				}
				
			}
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public static void update(Path path) {
		
		List<String> linesContent = new ArrayList<>();
		
		for (Task t : listTasks) {
			
			String line = "{\"id\":\"%s\",\"description\":\"%s\",\"status\":\"%s\",\"createdAt\":\"%s\",\"updatedAt\":\"%s\"}".formatted
					(
					t.getId(), 
					t.getDescription(),
					t.getStatus(),
					t.getCreatedAt(),
					t.getUpdatedAt()
					);
			linesContent.add(line);
		}
		
		String content = "[\n" + String.join(",\n", linesContent) + "\n]";
		
		
		try {
			Files.writeString(path, content);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
}
