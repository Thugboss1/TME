// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.http;

import java.util.Iterator;
import java.util.Set;
import java.util.Map;
import java.io.IOException;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.io.OutputStream;
import java.nio.charset.Charset;

public class HttpPipelineSender extends Thread
{
    private HttpPipelineConnection httpPipelineConnection;
    private static final String CRLF = "\r\n";
    private static Charset ASCII;
    
    public HttpPipelineSender(final HttpPipelineConnection httpPipelineConnection) {
        super("HttpPipelineSender");
        this.httpPipelineConnection = null;
        this.httpPipelineConnection = httpPipelineConnection;
    }
    
    @Override
    public void run() {
        HttpPipelineRequest hpr = null;
        try {
            this.connect();
            while (!Thread.interrupted()) {
                hpr = this.httpPipelineConnection.getNextRequestSend();
                final HttpRequest req = hpr.getHttpRequest();
                final OutputStream out = this.httpPipelineConnection.getOutputStream();
                this.writeRequest(req, out);
                this.httpPipelineConnection.onRequestSent(hpr);
            }
        }
        catch (final InterruptedException e) {}
        catch (final Exception e2) {
            this.httpPipelineConnection.onExceptionSend(hpr, e2);
        }
    }
    
    private void connect() throws IOException {
        final String host = this.httpPipelineConnection.getHost();
        final int port = this.httpPipelineConnection.getPort();
        final Proxy proxy = this.httpPipelineConnection.getProxy();
        final Socket socket = new Socket(proxy);
        socket.connect(new InetSocketAddress(host, port), 5000);
        this.httpPipelineConnection.setSocket(socket);
    }
    
    private void writeRequest(final HttpRequest req, final OutputStream out) throws IOException {
        this.write(out, req.getMethod() + " " + req.getFile() + " " + req.getHttp() + "\r\n");
        final Map<String, String> headers = req.getHeaders();
        final Set<String> keySet = headers.keySet();
        for (final String key : keySet) {
            final String val = req.getHeaders().get(key);
            this.write(out, key + ": " + val + "\r\n");
        }
        this.write(out, "\r\n");
    }
    
    private void write(final OutputStream out, final String str) throws IOException {
        final byte[] bytes = str.getBytes(HttpPipelineSender.ASCII);
        out.write(bytes);
    }
    
    static {
        HttpPipelineSender.ASCII = Charset.forName("ASCII");
    }
}
