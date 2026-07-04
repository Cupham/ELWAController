package dxe.echonet.property.group02;

import org.json.JSONObject;

import dxe.echonet.property.ELProperty;
import echowand.common.EPC;
import utils.echonet.eConverter;

public class ElectricLockPPE5 extends ELProperty {
	public ElectricLockPPE5() {
		super(EPC.xE5, null, "alarmStatus");

	}

	public ElectricLockPPE5(byte[] edt) {
		super(EPC.xE5, edt, "alarmStatus");
	}

	@Override
	public byte[] edtFromString(JSONObject input) {
		return new byte[] { eConverter.AlarmStatusEnum.valueOf(input.getString(propertyName)).code() };
	}

	@Override
	public JSONObject edtToStringValue() {
		if(edt == null ) {
			return null;
		} else {
			JSONObject obj = new JSONObject();
			obj.put(propertyName,eConverter.AlarmStatusEnum.fromCode(edt[0]).toString());
			return obj;
		}
	}

}
