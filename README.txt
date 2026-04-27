Task-cli creates a json file on the directory where the programm is launched, storing tasks.

The commands are: "add","delete","update","mark-in-progress","mark-done","list";
- "add" needs to be followed by a description about the task needed to be registered;
- "delete" needs to be followed by the id of the task needed to be removed;
- "update" needs to be followed by the id and a new description of the task needed to be updated;
- "mark-in-progress", followed by task's id, changes the status of it into "in-progress";
- "mark-done", followed by the task's id, changes the status of it into "done";
- "list", alone, lists all the tasks stored in the json file. It can be followed by:
	- "done", listing all the tasks with the status "done";
	- "todo", listing all the tasks with the status "todo";
	- "in-progress", listing all the tasks with the status "in-progress";ù

https://roadmap.sh/projects/task-tracker
