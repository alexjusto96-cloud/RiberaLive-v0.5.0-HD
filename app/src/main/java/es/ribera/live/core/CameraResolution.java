package es.ribera.live.core;

/** Fixed camera presets. These are RTSP requests, not guaranteed camera output sizes. */
public enum CameraResolution {
    STABLE("stable",720,400), HD("hd",1280,720);

    public final String id;
    public final int width,height;
    CameraResolution(String id,int width,int height){this.id=id;this.width=width;this.height=height;}
    public static CameraResolution fromId(String id){return HD.id.equals(id)?HD:STABLE;}
    public String label(){return width+" × "+height;}
    public String url(){return "rtsp://192.168.1.1/MJPG?W="+width+"&H="+height+"&Q=50&BR=5000000";}
    public boolean matches(int w,int h){return width==w&&height==h;}
}
