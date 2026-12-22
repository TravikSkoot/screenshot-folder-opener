package de.travikskoot.screenshotfolderopener.client.util;

import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.win32.StdCallLibrary;
import com.sun.jna.win32.W32APIOptions;

import java.nio.file.Path;

final class SFOWindowsReveal {
    private interface Shell32 extends StdCallLibrary {
        Shell32 INSTANCE = Native.load("shell32", Shell32.class, W32APIOptions.UNICODE_OPTIONS);

        Pointer ILCreateFromPathW(String path);

        void ILFree(Pointer pidl);

        int SHOpenFolderAndSelectItems(Pointer pidlFolder, int cidl, Pointer[] apidl, int flags);
    }

    private interface Ole32 extends StdCallLibrary {
        Ole32 INSTANCE = Native.load("ole32", Ole32.class, W32APIOptions.UNICODE_OPTIONS);

        int CoInitializeEx(Pointer reserved, int coInit);

        void CoUninitialize();
    }

    private static final int COINIT_APARTMENTTHREADED = 0x2;

    private SFOWindowsReveal() {
    }

    static boolean reveal(Path file) {
        boolean[] success = {false};
        Thread thread = new Thread(() -> {
            int init = Ole32.INSTANCE.CoInitializeEx(null, COINIT_APARTMENTTHREADED);
            Pointer pidl = null;
            try {
                pidl = Shell32.INSTANCE.ILCreateFromPathW(file.toAbsolutePath().toString());
                if (pidl != null) {
                    success[0] = Shell32.INSTANCE.SHOpenFolderAndSelectItems(pidl, 0, null, 0) == 0;
                }
            } finally {
                if (pidl != null) {
                    Shell32.INSTANCE.ILFree(pidl);
                }
                if (init >= 0) {
                    Ole32.INSTANCE.CoUninitialize();
                }
            }
        }, "sfo-reveal");
        thread.start();
        try {
            thread.join(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return success[0];
    }
}
