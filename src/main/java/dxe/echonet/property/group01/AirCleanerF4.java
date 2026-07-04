package dxe.echonet.property.group01;

import org.json.JSONObject;

import dxe.echonet.property.ELProperty;
import echowand.common.EPC;

public class AirCleanerF4 extends ELProperty {
	public AirCleanerF4() {
		super(EPC.xF4, null, "customF4");

	}

	public AirCleanerF4(byte[] edt) {
		super(EPC.xF4, edt, "customF4");
		for(byte val : edt) {
			System.out.println(String.format("customF4 ------ 0x%02X-------",val));
		}
	}

	@Override
	public byte[] edtFromString(JSONObject input) {
		return null;
	}

	@Override
	public JSONObject edtToStringValue() {

		return null;
	}

}
