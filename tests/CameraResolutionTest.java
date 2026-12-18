package es.ribera.live.core;

public final class CameraResolutionTest {
    private static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    public static void main(String[] args){
        CameraResolution stable=CameraResolution.STABLE,hd=CameraResolution.HD;
        check(stable.url().equals("rtsp://192.168.1.1/MJPG?W=720&H=400&Q=50&BR=5000000"),"legacy request unchanged");
        check(hd.url().equals("rtsp://192.168.1.1/MJPG?W=1280&H=720&Q=50&BR=5000000"),"HD request");
        check(RtspClient.CAMERA_URL.equals(stable.url()),"legacy default");
        check(CameraResolution.fromId(null)==stable&&CameraResolution.fromId("unknown")==stable,"safe default");
        check(CameraResolution.fromId("stable")==stable&&CameraResolution.fromId("hd")==hd,"selection round trip");
        check(hd.matches(1280,720)&&!hd.matches(640,360)&&!hd.matches(720,400),"reported dimensions, no false HD");
        check(hd.label().equals("1280 × 720"),"label");
        System.out.println("OK: perfiles, URL, retorno estable y verificación HD.");
    }
}
