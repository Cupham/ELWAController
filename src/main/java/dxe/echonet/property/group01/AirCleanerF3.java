package dxe.echonet.property.group01;

import org.json.JSONObject;

import dxe.echonet.property.ELProperty;
import echowand.common.EPC;

public class AirCleanerF3 extends ELProperty {
	public AirCleanerF3() {
		super(EPC.xF3, null, "customF3");

	}

	public AirCleanerF3(byte[] edt) {
		super(EPC.xF3, edt, "customF3");
		for(byte val : edt) {
			System.out.println(String.format("customF3 ------ 0x%02X-------",val));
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
