package pl.mkrstudio.truefootballnm.fragments;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.fragment.app.Fragment;
import pl.mkrstudio.truefootballnm.R;
import pl.mkrstudio.truefootballnm.objects.UserData;

/* loaded from: classes2.dex */
public class ConfidenceFragment extends Fragment {
    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (container == null) {
            return null;
        }
        View inflate = inflater.inflate(R.layout.fragment_confidence, container, false);
        showConfidences((UserData) getActivity().getApplication(), inflate);
        return inflate;
    }

    public void showConfidences(UserData ud, View view) {
        if (view == null) {
            view = getView();
        }
        ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.federation);
        ProgressBar progressBar2 = (ProgressBar) view.findViewById(R.id.fans);
        ProgressBar progressBar3 = (ProgressBar) view.findViewById(R.id.players);
        ProgressBar progressBar4 = (ProgressBar) view.findViewById(R.id.media);
        drawProgress(progressBar, ud.getFederationConfidence());
        drawProgress(progressBar2, ud.getFansConfidence());
        drawProgress(progressBar3, ud.getPlayersConfidence());
        drawProgress(progressBar4, ud.getMediaConfidence());
    }

    private void drawProgress(ProgressBar pb, int value) {
        Rect bounds = pb.getProgressDrawable().getBounds();
        pb.setProgress(value);
        pb.getProgressDrawable().setBounds(bounds);
    }
}
