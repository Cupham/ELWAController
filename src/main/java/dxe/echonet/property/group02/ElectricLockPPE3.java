package dxe.echonet.property.group02;

import org.json.JSONObject;

import dxe.echonet.property.ELProperty;
import echowand.common.EPC;

public class ElectricLockPPE3 extends ELProperty {
	public ElectricLockPPE3() {
		super(EPC.xE3, null, "doorGuardLocked");

	}

	public ElectricLockPPE3(byte[] edt) {
		super(EPC.xE3, edt, "doorGuardLocked");
	}

	@Override
	public byte[] edtFromString(JSONObject input) {
		boolean b = input.getBoolean(propertyName);
		if (b) {
			return new byte[] { 0x41 };
		} else {
			return new byte[] { 0x42 };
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
