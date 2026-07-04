package dxe.echonet.property.group02;

import org.json.JSONObject;

import dxe.echonet.property.ELProperty;
import echowand.common.EPC;
import utils.echonet.eConverter;

public class CurtainPPE0 extends ELProperty {
	public CurtainPPE0() {
		super(EPC.xE0, null, "openCloseOperation");

	}

	public CurtainPPE0(byte[] edt) {
		super(EPC.xE0, edt, "openCloseOperation");
	}

	@Override
	public byte[] edtFromString(JSONObject input) {
		return new byte[] { eConverter.OpenCloseOperationEnum.valueOf(input.getString(propertyName)).code() };
	}

	@Override
	public JSONObject edtToStringValue() {
		if(edt == null ) {
			return null;
		} else {
			JSONObject obj = new JSONObject();
			obj.put(propertyName,eConverter.OpenCloseOperationEnum.fromCode(edt[0]).toString());
			return obj;
		}
	}

}
