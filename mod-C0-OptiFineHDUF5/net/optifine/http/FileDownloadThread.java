// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.http;

public class FileDownloadThread extends Thread
{
    private String urlString;
    private IFileDownloadListener listener;
    
    public FileDownloadThread(final String urlString, final IFileDownloadListener listener) {
        this.urlString = null;
        this.listener = null;
        this.urlString = urlString;
        this.listener = listener;
    }
    
    @Override
    public void run() {
        try {
            final byte[] bytes = HttpPipeline.get(this.urlString, bib.z().M());
            this.listener.fileDownloadFinished(this.urlString, bytes, null);
        }
        catch (final Exception e) {
            this.listener.fileDownloadFinished(this.urlString, null, e);
        }
    }
    
    public String getUrlString() {
        return this.urlString;
    }
    
    public IFileDownloadListener getListener() {
        return this.listener;
    }
}
