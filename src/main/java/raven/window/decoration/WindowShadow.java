package raven.window.decoration;

import com.sun.jna.Native;
import com.sun.jna.Structure;
import com.sun.jna.platform.win32.WinDef.HWND;
import com.sun.jna.platform.win32.WinDef.RECT;
import com.sun.jna.platform.win32.WinNT.HRESULT;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.win32.StdCallLibrary;

import java.util.Arrays;
import java.util.List;

public class WindowShadow {

    public static void enableWindowShadow(HWND hWnd) {
        Dwmapi dwmapi = (Dwmapi) Native.load("Dwmapi", Dwmapi.class);
        if (DwmIsCompositionEnabled(dwmapi)) {
            RECT rcWindow = new RECT();
            User32Ex.INSTANCE.GetWindowRect(hWnd, rcWindow);
            Dwmapi.MARGINS margins = new Dwmapi.MARGINS();
            margins.cxLeftWidth = 1;
            margins.cxRightWidth = 1;
            margins.cyTopHeight = 1;
            margins.cyBottomHeight = 1;
            dwmapi.DwmExtendFrameIntoClientArea(hWnd, margins);
        }
    }

    private static boolean DwmIsCompositionEnabled(Dwmapi dwmapi) {
        IntByReference isEnabled = new IntByReference();
        HRESULT hr = dwmapi.DwmIsCompositionEnabled(isEnabled);
        return hr.intValue() == 0 && isEnabled.getValue() != 0;
    }

    private interface Dwmapi extends StdCallLibrary {

        HRESULT DwmIsCompositionEnabled(IntByReference isEnabled);

        HRESULT DwmExtendFrameIntoClientArea(HWND hWnd, MARGINS margins);

        public class MARGINS extends Structure {

            public int cxLeftWidth;
            public int cxRightWidth;
            public int cyTopHeight;
            public int cyBottomHeight;

            @Override
            protected List<String> getFieldOrder() {
                return Arrays.asList("cxLeftWidth", "cxRightWidth", "cyTopHeight", "cyBottomHeight");
            }
        }
    }
}
