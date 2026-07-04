package dxe.echonet.property.group02;

import org.json.JSONObject;

import dxe.echonet.property.ELProperty;
import echowand.common.EPC;

public class ElectricLockPPE7 extends ELProperty {
	public ElectricLockPPE7() {
		super(EPC.xE7, null, "replaceBatteryLevel");

	}

	public ElectricLockPPE7(byte[] edt) {
		super(EPC.xE7, edt, "replaceBatteryLevel");
	}

	@Override
	public byte[] edtFromString(JSONObject input) {
		boolean b = input.getBoolean(propertyName);
		if (b) {
			return new byte[] { 0x41 };
		} else {
			return new byte[] { 0x40 };
		}
	}

	@Override
	public JSONObject edtToStringValue() {
		if(edt == null) {
			return null;
		} else {
			JSONObject obj = new JSONObject();
			if (this.edt[0] == (byte) 0x41) {
				obj.put(this.propertyName, true);
			} else  {
				obj.put(this.propertyName, false);
			} 
			return obj;
		}
		
	}

}
