package com.test1;

public class ElectronicsOperatingSystem {
	private long osId;
	private String osName;
	private String osVersion;
	private String KernelType;
	private String supportedArchitecture;
	private String manufacturer;
	private String releaseDate;
	private String endOfSupportDate;
	private String licenseType;
	private String securityPatchLevel;
	private String status;

	public ElectronicsOperatingSystem() {

	}

	public ElectronicsOperatingSystem(long osId, String osName, String osVersion, String kernelType,
			String supportedArchitecture, String manufacturer, String releaseDate, String endOfSupportDate,
			String licenseType, String securityPatchLevel, String status) {
		super();
		this.osId = osId;
		this.osName = osName;
		this.osVersion = osVersion;
		KernelType = kernelType;
		this.supportedArchitecture = supportedArchitecture;
		this.manufacturer = manufacturer;
		this.releaseDate = releaseDate;
		this.endOfSupportDate = endOfSupportDate;
		this.licenseType = licenseType;
		this.securityPatchLevel = securityPatchLevel;
		this.status = status;
	}

	public long getOsId() {
		return osId;
	}

	public void setOsId(long osId) {
		this.osId = osId;
	}

	public String getOsName() {
		return osName;
	}

	public void setOsName(String osName) {
		this.osName = osName;
	}

	public String getOsVersion() {
		return osVersion;
	}

	public void setOsVersion(String osVersion) {
		this.osVersion = osVersion;
	}

	public String getKernelType() {
		return KernelType;
	}

	public void setKernelType(String kernelType) {
		KernelType = kernelType;
	}

	public String getSupportedArchitecture() {
		return supportedArchitecture;
	}

	public void setSupportedArchitecture(String supportedArchitecture) {
		this.supportedArchitecture = supportedArchitecture;
	}

	public String getManufacturer() {
		return manufacturer;
	}

	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}

	public String getReleaseDate() {
		return releaseDate;
	}

	public void setReleaseDate(String releaseDate) {
		this.releaseDate = releaseDate;
	}

	public String getEndOfSupportDate() {
		return endOfSupportDate;
	}

	public void setEndOfSupportDate(String endOfSupportDate) {
		this.endOfSupportDate = endOfSupportDate;
	}

	public String getLicenseType() {
		return licenseType;
	}

	public void setLicenseType(String licenseType) {
		this.licenseType = licenseType;
	}

	public String getSecurityPatchLevel() {
		return securityPatchLevel;
	}

	public void setSecurityPatchLevel(String securityPatchLevel) {
		this.securityPatchLevel = securityPatchLevel;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
