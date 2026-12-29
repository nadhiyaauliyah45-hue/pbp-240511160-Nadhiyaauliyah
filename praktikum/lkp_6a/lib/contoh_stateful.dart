import 'package:flutter/material.dart';

// StatefulWidget: tampilan bisa berubah lewat setState()
class ContohStateful extends StatefulWidget {
  const ContohStateful({Key? key}) : super(key: key);

  @override
  State<ContohStateful> createState() => _ContohStatefulState();
}

class _ContohStatefulState extends State<ContohStateful> {
  int hitung = 0;

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('Contoh StatefulWidget'),
      ),
      body: Center(
        child: Text('Tombol ditekan $hitung kali'),
      ),
      floatingActionButton: FloatingActionButton(
        onPressed: () {
          setState(() {
            hitung++;
          });
        },
        child: const Icon(Icons.add),
      ),
    );
  }
}
