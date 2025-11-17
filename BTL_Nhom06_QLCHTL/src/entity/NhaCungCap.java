package entity;

public class NhaCungCap {
	private String maNCC, tenNCC, diaChi, sDT, email;

	public NhaCungCap(String maNCC, String tenNCC, String diaChi, String sDT, String email) {
		this.maNCC = maNCC;
		this.tenNCC = tenNCC;
		this.diaChi = diaChi;
		this.sDT = sDT;
		this.email = email;
	}

	public NhaCungCap(String maNCC, String tenNCC) {
		this.maNCC = maNCC;
		this.tenNCC = tenNCC;
	}

	public String getMaNCC() {
		return maNCC;
	}

	public void setMaNCC(String maNCC) {
		this.maNCC = maNCC;
	}

	public String getTenNCC() {
		return tenNCC;
	}

	public void setTenNCC(String tenNCC) {
		this.tenNCC = tenNCC;
	}

	public String getDiaChi() {
		return diaChi;
	}

	public void setDiaChi(String diaChi) {
		this.diaChi = diaChi;
	}

	public String getsDT() {
		return sDT;
	}

	public void setsDT(String sDT) {
		this.sDT = sDT;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return tenNCC;
	}

	public Object[] addRowTable() {
		if (diaChi == null || diaChi.isEmpty() && sDT == null || sDT.isEmpty() && email == null || email.isEmpty()) {
			return new Object[] { maNCC, tenNCC, "", "", "" };
		} else {
			return new Object[] { maNCC, tenNCC, diaChi, sDT, email };
		}
	}

}
