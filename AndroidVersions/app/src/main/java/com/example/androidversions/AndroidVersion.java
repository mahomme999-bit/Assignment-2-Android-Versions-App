package com.example.androidversions;

public class AndroidVersion {
    private final int imageResId;
    private final String codeName;
    private final String version;
    private final int releaseIndex;

    public AndroidVersion(int imageResId, String codeName, String version, int releaseIndex) {
        this.imageResId = imageResId;
        this.codeName = codeName;
        this.version = version;
        this.releaseIndex = releaseIndex;
    }

    public int getImageResId() {
        return imageResId;
    }

    public String getCodeName() {
        return codeName;
    }

    public String getVersion() {
        return version;
    }

    public int getReleaseIndex() {
        return releaseIndex;
    }
}
