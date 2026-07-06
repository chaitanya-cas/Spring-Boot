package cas.SpringSetterInjection02;

public class Motor {

	private int motorId;
	private String motorType;

	public int getMotorId() {
		return motorId;
	}

	public void setMotorId(int motorId) {
		this.motorId = motorId;
	}

	public String getMotorType() {
		return motorType;
	}

	public void setMotorType(String motorType) {
		this.motorType = motorType;
	}

	@Override
	public String toString() {
		return "Motor [motorId=" + motorId + ", motorType=" + motorType + "]";
	}

	
}
