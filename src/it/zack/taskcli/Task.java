package it.zack.taskcli;

public class Task {
	private String id;
	private String description;
	private String status;
	private String createdAt;
	private String updatedAt = "null";
	
	public Task(String newId, String newDescription, String newCreatedAt) {
		this.id = newId;
		this.description = newDescription;
		this.createdAt = newCreatedAt;
		this.status = "todo";
	}
	
	public Task(String newId, String newDescription, String newStatus, String newCreatedAt, String newUpdatedAt) {
		this.id = newId;
		this.description = newDescription;
		this.createdAt = newCreatedAt;
		this.status = newStatus;
		this.updatedAt = newUpdatedAt;
	}
	
	//GETTER and SETTER
	
	public String getId () {
		return this.id;
	}
	
	public String getDescription() {
		return this.description;
	}
	
	public String getStatus() {
		return this.status;
	}
	
	public String getCreatedAt() {
		return this.createdAt;
	}
	
	public String getUpdatedAt() {
		return this.updatedAt;
	}
	
	
	public void setStatus(String newStatus) {
		this.status = newStatus;
	}
	
	public void setDescription(String newDescription) {
		this.description = newDescription;
	}
	
	public void setUpdatedAt(String newUpdatedAt) {
		this.updatedAt = newUpdatedAt;
	}
}
