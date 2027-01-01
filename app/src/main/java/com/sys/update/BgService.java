package com.sys.update;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

public class BgService extends Service {
    public BgService() { }
    @Override public IBinder onBind(Intent i) { return null; }
}
