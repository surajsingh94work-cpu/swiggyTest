import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.swiggytest.R
import com.example.swiggytest.viewmodel.Viewmodel
import androidx.compose.foundation.lazy.items
import com.example.swiggytest.model.Movie
import com.example.swiggytest.viewmodel.RequestState

@Composable
fun HomeScreen(){
    val searchText = remember { mutableStateOf("") }
    val viewmodel= Viewmodel()
    val moviesList = viewmodel.moviesList.value
    val list:List<Movie> by remember { mutableStateOf(emptyList()) }
//    when(moviesList.value){
//        is RequestState.SUCCESS ->{
//           list=moviesList.value.
//        }
//        is RequestState.FAILURE ->{
//
//        }
//        is RequestState.LOADING ->{
//        }
//        else ->{}
//    }

    Scaffold(
        topBar = {HomeTopBar("Movies",false)},
        content = {
            Surface(modifier = Modifier.padding(it)) {

                LazyColumn(modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)) {
                    item {
                        SearchBox(searchText.value, onTextChange = { text ->
                            searchText.value = text
                        }) {
                            viewmodel.getMovies(searchText.value)
                        }
                    }
                    items(moviesList){

                    }



                }


            }
        }
    )

}

@Composable
fun MovieItem(modifier: Modifier = Modifier) {

}
@Composable
fun SearchBox(text: String,onTextChange:(String)-> Unit,onSearchClicked:()-> Unit){
    Row(modifier = Modifier.fillMaxWidth()) {
        OutlinedTextField(
            text,
            onValueChange = { onTextChange(it) },
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .height(60.dp)
        )
        Button(onClick = {onSearchClicked()}) {
            Text("Search", fontSize = 16.sp)
        }
    }


}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeTopBar(title: String,showBackIcon: Boolean){
    TopAppBar(
        title = { Text(title, fontSize = 20.sp, color = Color.Black) },
        navigationIcon = {if (showBackIcon) Image(painter = painterResource(R.drawable.baseline_arrow_back_ios_24), contentDescription = "back icon", modifier = Modifier.size(24.dp)) },
        actions = {}
    )
}