package mx.edu.utez.calculadoramvvm.ui.components



import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mx.edu.utez.calculadoramvvm.R
import mx.edu.utez.calculadoramvvm.data.model.Licencia
import mx.edu.utez.calculadoramvvm.data.model.Persona
import mx.edu.utez.calculadoramvvm.ui.theme.CalculadoraMVVMTheme

//Representa una sola persona
@Composable
fun LicenciaCard(p: Licencia, x: (Licencia) -> Unit){
    Column{
        Card (
            modifier = Modifier.clickable{x(p)}
        ) {
            Row (verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(p.imagenMorelos),
                    contentDescription = "imagen de la persona",
                    modifier = Modifier.width(30.dp)
                )
                Column {
                    Text(text = p.titulo, fontWeight = FontWeight.Bold, fontSize = 13.sp,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth())
                    Text(text = p.subtitulo,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Row (verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(space = 30.dp)) {
                Image(
                    painter = painterResource(p.imagenUsuario),
                    contentDescription = "imagen de la persona",
                    modifier = Modifier.size(width = 100.dp, height = 90.dp),
                    contentScale = ContentScale.FillBounds
                )

                Column {
                    Text(text = p.nombre, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Row (verticalAlignment = Alignment.CenterVertically){
                        Text("RFC: ")
                        Text(text = p.rfc)
                    }

                    Row (verticalAlignment = Alignment.CenterVertically){
                        Text("Nacionalidad: ")
                        Text(text = p.nacionalidad)
                    }

                    Row (verticalAlignment = Alignment.CenterVertically){
                        Text("Expedicion: ")
                        Text(text = p.expedicion)
                    }

                    Row (verticalAlignment = Alignment.CenterVertically){
                        Text("vencimiento: ")
                        Text(text = p.vencimiento)
                    }

                    Row (verticalAlignment = Alignment.CenterVertically){
                        Text("periodo: ")
                        Text(text = p.periodo)
                    }

                    Row (verticalAlignment = Alignment.CenterVertically){
                        Text("Antiguedad: ")
                        Text(text = p.antiguedad)
                    }

                    Row (verticalAlignment = Alignment.CenterVertically){

                        Text(text = p.tipo, fontWeight = FontWeight.Bold, fontSize = 13.sp)

                    }
                }
            }


        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewLicenciaCard(){
    val p = Licencia(
        1,
        "Gobierno del Estado de Morelos",
        "Licencia Para Condcir",
        "Samuel Rivera Robles",
        "Rivera Robles",
        "S4575GTRFSY6",
        "Mexicana",
        "18/02/2021",
        "18/02/2024",
        "Diez Años",
        "18/02/2022",
        "Automovilista",
        R.drawable.morelos,
        R.drawable.maleprofile,
    )
    CalculadoraMVVMTheme {
        LicenciaCard(p) { }
    }
}