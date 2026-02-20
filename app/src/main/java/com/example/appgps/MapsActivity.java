package com.example.appgps;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;

public class MapsActivity extends AppCompatActivity implements OnMapReadyCallback {

    private static final int REQUEST_LOCATION = 100;
    private GoogleMap mMap;
    private FusedLocationProviderClient fusedLocationClient;
    private String pais;
    private LatLng capital;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_maps);

        pais = getIntent().getStringExtra("PAIS");
        if(pais == null) pais = "ES"; // default España

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        Button btnJugar = findViewById(R.id.btnJugar);
        btnJugar.setOnClickListener(v -> {
            Intent intent = new Intent(MapsActivity.this, FlagActivity.class);
            intent.putExtra("PAIS", pais);
            startActivity(intent);
        });

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;

        // Capital según país
        switch (pais){
            case "ES": capital = new LatLng(40.4168,-3.7038); break;
            case "FR": capital = new LatLng(48.8566,2.3522); break;
            case "IT": capital = new LatLng(41.9028,12.4964); break;
            case "DE": capital = new LatLng(52.5200,13.4050); break;
            case "US": capital = new LatLng(38.9072,-77.0369); break;
            case "BR": capital = new LatLng(-15.7939,-47.8828); break;
            case "AR": capital = new LatLng(-34.6037,-58.3816); break;
            case "JP": capital = new LatLng(35.6895,139.6917); break;
            case "CN": capital = new LatLng(39.9042,116.4074); break;
            case "MX": capital = new LatLng(19.4326,-99.1332); break;
            default: capital = new LatLng(0,0);
        }

        if(ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED
                && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED){

            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    REQUEST_LOCATION);
            return;
        }

        fusedLocationClient.getLastLocation().addOnSuccessListener(this, location -> {
            if(location != null){
                LatLng miUbicacion = new LatLng(location.getLatitude(), location.getLongitude());

                // Marcadores
                mMap.addMarker(new MarkerOptions().position(miUbicacion).title("Tu ubicación"));
                mMap.addMarker(new MarkerOptions().position(capital).title("Capital: " + CountryData.getNombre(pais)));

                // Línea de ruta
                mMap.addPolyline(new PolylineOptions().add(miUbicacion, capital));

                mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(miUbicacion,5));
            } else {
                Toast.makeText(this,"Ubicación no disponible",Toast.LENGTH_LONG).show();
            }
        });
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if(requestCode == REQUEST_LOCATION && grantResults.length > 0
                && grantResults[0] == PackageManager.PERMISSION_GRANTED){
            onMapReady(mMap);
        } else {
            Toast.makeText(this,"Permiso de ubicación denegado",Toast.LENGTH_LONG).show();
        }
    }
}
