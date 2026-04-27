package it.zack.taskcli;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalTime;	

 //TODO There's a problem to fix about the tasks having the same id. Cause of problem would be the assignment of the id on the Add method.

public class Main {

	public static void main(String[] args) {
		
		final String[] commands = {"add","delete","update","mark-in-progress","mark-done","list","done", "todo", "in-progress"};
		boolean validArgument = false;
		
		//Create an empty Json files if doesn't exist. Otherwise will get the path to that file.
		Path pathJson = Path.of("tasks.json");
		if(Files.notExists(pathJson)) {
			try {
				Files.writeString(pathJson, "[\n]");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		//Check if command lines arguments are valid
		if (args.length > 0) {
			for (int i = 0; i < commands.length; i++) {
				if(args[0].equals(commands[i])) {
					validArgument = true;
				}
			}		
		}
		
		
		if(validArgument) {
			
			TaskManager.load(pathJson);
			
			switch (args[0]) {
			
				case "add":
					if(args.length > 1) {
						String newTaskId = TaskManager.add(args[1]);
						System.out.printf("Task added successfully (ID:%s)\n", newTaskId);
					}
					else {
						return;	
					}
					break;
					
				case "delete":
					if(args.length > 1) {
						TaskManager.delete(args[1]);
					}
					break;
					
				case "update":
					if(args.length > 2) {
						TaskManager.update(args[1], args[2]);
					}
					break;
					
				case "list":
					if(args.length > 1) {
						if (args.length > 2) {
							if(args[1].equals("done")) {
								TaskManager.listTasksDone();
							}
							else if(args[1].equals("todo")) {
								TaskManager.listTasksTodo();
							}
							else if(args[1].equals("in-progress")) {
								TaskManager.listTasksInProgress();
							}
						}
						TaskManager.listTasks();
					}
					break;
					
				case "mark-in-progress":
					if(args.length > 1) {
						TaskManager.markInPorgress(args[1]);
					}
					break;
					
				case "mark-done":
					if(args.length > 1) {
						TaskManager.markDone(args[1]);
					}
					break;
				default:
					return;
			}
			
			TaskManager.update(pathJson);
		}
		else {
			return;
		}
		
		
	}

}
