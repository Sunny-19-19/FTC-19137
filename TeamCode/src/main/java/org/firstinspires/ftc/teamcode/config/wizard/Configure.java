package org.firstinspires.ftc.teamcode.config.wizard;

//TODO: Finish Server Side request handling

import android.content.res.AssetManager;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import java.io.IOException;
import java.io.InputStream;

import fi.iki.elonen.NanoHTTPD;

public class Configure extends LinearOpMode {

    private Server server;

    @Override
    public void runOpMode() throws InterruptedException {

        try{
            server = new Server(1919, hardwareMap.appContext.getAssets());
            telemetry.addData("Server", "Started on port 1919");
        } catch (IOException e) {
            telemetry.addData("Server", "Failed to start: "+e.getMessage());
        }

    }

    private static class Server extends NanoHTTPD{

        private final AssetManager assets;

        public Server(int port, AssetManager assets) throws IOException {
            super(port);
            this.assets = assets;
            start(NanoHTTPD.SOCKET_READ_TIMEOUT, false);
        }

        @Override
        public Response serve(IHTTPSession session) {

            String uri = session.getUri();

            if(uri.equals("/") || uri.equals("/config.html")){
                return serveAsset("config.html", "text/html");
            } else if(uri.equals("/style.css")){
                return serveAsset("style.css", "text/css");
            }

            return super.serve(session);
        }

        private Response serveAsset(String filename, String mimeType) {
            try{
                InputStream inputStream = assets.open(filename);
                return newChunkedResponse(Response.Status.OK, mimeType, inputStream);
            } catch (Exception e){
                return newFixedLengthResponse(Response.Status.INTERNAL_ERROR, "text/plain", "Error reading file");
            }
        }
    }
}
