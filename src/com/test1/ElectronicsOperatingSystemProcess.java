package com.test1;

public class ElectronicsOperatingSystemProcess {
	private long processId;
	private long osId;
	private String processName;
	private String processType;
	private String processPriority;
	private long cpuUsagePercentage;
	private long memoryUsageMb;
	private long threadCount;
	private String processOwner;
	private String startTime;
	private long uptimeSeconds;
	private String processState;
	private String status;

	public ElectronicsOperatingSystemProcess() {

	}

	public ElectronicsOperatingSystemProcess(long processId, long osId, String processName, String processType,
			String processPriority, long cpuUsagePercentage, long memoryUsageMb, long threadCount, String processOwner,
			String startTime, long uptimeSeconds, String processState, String status) {
		super();
		this.processId = processId;
		this.osId = osId;
		this.processName = processName;
		this.processType = processType;
		this.processPriority = processPriority;
		this.cpuUsagePercentage = cpuUsagePercentage;
		this.memoryUsageMb = memoryUsageMb;
		this.threadCount = threadCount;
		this.processOwner = processOwner;
		this.startTime = startTime;
		this.uptimeSeconds = uptimeSeconds;
		this.processState = processState;
		this.status = status;
	}

	public long getProcessId() {
		return processId;
	}

	public void setProcessId(long processId) {
		this.processId = processId;
	}

	public long getOsId() {
		return osId;
	}

	public void setOsId(long osId) {
		this.osId = osId;
	}

	public String getProcessName() {
		return processName;
	}

	public void setProcessName(String processName) {
		this.processName = processName;
	}

	public String getProcessType() {
		return processType;
	}

	public void setProcessType(String processType) {
		this.processType = processType;
	}

	public String getProcessPriority() {
		return processPriority;
	}

	public void setProcessPriority(String processPriority) {
		this.processPriority = processPriority;
	}

	public long getCpuUsagePercentage() {
		return cpuUsagePercentage;
	}

	public void setCpuUsagePercentage(long cpuUsagePercentage) {
		this.cpuUsagePercentage = cpuUsagePercentage;
	}

	public long getMemoryUsageMb() {
		return memoryUsageMb;
	}

	public void setMemoryUsageMb(long memoryUsageMb) {
		this.memoryUsageMb = memoryUsageMb;
	}

	public long getThreadCount() {
		return threadCount;
	}

	public void setThreadCount(long threadCount) {
		this.threadCount = threadCount;
	}

	public String getProcessOwner() {
		return processOwner;
	}

	public void setProcessOwner(String processOwner) {
		this.processOwner = processOwner;
	}

	public String getStartTime() {
		return startTime;
	}

	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}

	public long getUptimeSeconds() {
		return uptimeSeconds;
	}

	public void setUptimeSeconds(long uptimeSeconds) {
		this.uptimeSeconds = uptimeSeconds;
	}

	public String getProcessState() {
		return processState;
	}

	public void setProcessState(String processState) {
		this.processState = processState;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
